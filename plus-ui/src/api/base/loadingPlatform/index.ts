import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { LoadingPlatformVO, LoadingPlatformForm, LoadingPlatformQuery } from '@/api/base/loadingPlatform/types';

/**
 * 查询装卸台信息列表
 * @param query
 * @returns {*}
 */

export const listLoadingPlatform = (query?: LoadingPlatformQuery): AxiosPromise<LoadingPlatformVO[]> => {
  return request({
    url: '/base/loadingPlatform/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询装卸台信息列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllLoadingPlatform = (query?: LoadingPlatformQuery): AxiosPromise<LoadingPlatformVO[]> => {
  return request({
    url: '/base/loadingPlatform/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询装卸台信息详细
 * @param id
 */
export const getLoadingPlatform = (id: string | number): AxiosPromise<LoadingPlatformVO> => {
  return request({
    url: '/base/loadingPlatform/' + id,
    method: 'get'
  });
};

/**
 * 新增装卸台信息
 * @param data
 */
export const addLoadingPlatform = (data: LoadingPlatformForm) => {
  return request({
    url: '/base/loadingPlatform',
    method: 'post',
    data: data
  });
};

/**
 * 修改装卸台信息
 * @param data
 */
export const updateLoadingPlatform = (data: LoadingPlatformForm) => {
  return request({
    url: '/base/loadingPlatform',
    method: 'put',
    data: data
  });
};

/**
 * 删除装卸台信息
 * @param id
 */
export const delLoadingPlatform = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/loadingPlatform/' + id,
    method: 'delete'
  });
};
