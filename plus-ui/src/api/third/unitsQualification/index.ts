import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { UnitsQualificationVO, UnitsQualificationForm, UnitsQualificationQuery } from '@/api/third/unitsQualification/types';

/**
 * 查询第三方单位资质列表
 * @param query
 * @returns {*}
 */

export const listUnitsQualification = (query?: UnitsQualificationQuery): AxiosPromise<UnitsQualificationVO[]> => {
  return request({
    url: '/third/unitsQualification/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询第三方单位资质列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllUnitsQualification = (query?: UnitsQualificationQuery): AxiosPromise<UnitsQualificationVO[]> => {
  return request({
    url: '/third/unitsQualification/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询第三方单位资质详细
 * @param id
 */
export const getUnitsQualification = (id: string | number): AxiosPromise<UnitsQualificationVO> => {
  return request({
    url: '/third/unitsQualification/' + id,
    method: 'get'
  });
};

/**
 * 新增第三方单位资质
 * @param data
 */
export const addUnitsQualification = (data: UnitsQualificationForm) => {
  return request({
    url: '/third/unitsQualification',
    method: 'post',
    data: data
  });
};

/**
 * 修改第三方单位资质
 * @param data
 */
export const updateUnitsQualification = (data: UnitsQualificationForm) => {
  return request({
    url: '/third/unitsQualification',
    method: 'put',
    data: data
  });
};

/**
 * 删除第三方单位资质
 * @param id
 */
export const delUnitsQualification = (id: string | number | Array<string | number>) => {
  return request({
    url: '/third/unitsQualification/' + id,
    method: 'delete'
  });
};
