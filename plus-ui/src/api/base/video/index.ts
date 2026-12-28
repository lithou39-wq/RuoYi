import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { VideoVO, VideoForm, VideoQuery } from '@/api/base/video/types';

/**
 * 查询视频监控设备信息列表
 * @param query
 * @returns {*}
 */

export const listVideo = (query?: VideoQuery): AxiosPromise<VideoVO[]> => {
  return request({
    url: '/base/video/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询视频监控设备信息详细
 * @param id
 */
export const getVideo = (id: string | number): AxiosPromise<VideoVO> => {
  return request({
    url: '/base/video/' + id,
    method: 'get'
  });
};

/**
 * 新增视频监控设备信息
 * @param data
 */
export const addVideo = (data: VideoForm) => {
  return request({
    url: '/base/video',
    method: 'post',
    data: data
  });
};

/**
 * 修改视频监控设备信息
 * @param data
 */
export const updateVideo = (data: VideoForm) => {
  return request({
    url: '/base/video',
    method: 'put',
    data: data
  });
};

/**
 * 删除视频监控设备信息
 * @param id
 */
export const delVideo = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/video/' + id,
    method: 'delete'
  });
};

/**
 * 获取所有视频监控设备列表
 */
export const listAllVideo = (): AxiosPromise<VideoVO[]> => {
  return request({
    url: '/base/video/listAll',
    method: 'get'
  });
};

